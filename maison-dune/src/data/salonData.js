import { LayoutGrid, Scissors, Flower2, Brush, Hand, Eye } from 'lucide-react';

export const CATEGORIES = [
  { name: 'Todos', icon: LayoutGrid },
  { name: 'Cabelo', icon: Scissors },
  { name: 'Spa & Estética', icon: Flower2 },
  { name: 'Maquiagem', icon: Brush },
  { name: 'Unhas', icon: Hand },
  { name: 'Sobrancelhas', icon: Eye },
];

export const SERVICES = [
    { id: 1, name: 'Corte Bordado', category: 'Cabelo', description: 'Corte personalizado com finalização e escova modeladora.', duration: 60, price: 120 },
    { id: 2, name: 'Hidratação Profunda', category: 'Cabelo', description: 'Máscara nutritiva com vapor para brilho e maciez.', duration: 45, price: 85 },
    { id: 3, name: 'Coloração com Mechas', category: 'Cabelo', description: 'Mechas iluminadas, tonalização e selagem.', duration: 180, price: 380 },
    { id: 4, name: 'Limpeza de Pele Profunda', category: 'Spa & Estética', description: 'Higienização, extração e máscara calmante.', duration: 75, price: 150 },
    { id: 5, name: 'Massagem Relaxante', category: 'Spa & Estética', description: 'Massagem corporal com óleos essenciais.', duration: 60, price: 140 },
    { id: 6, name: 'Maquiagem para Eventos', category: 'Maquiagem', description: 'Make completa com cílios e fixação de longa duração.', duration: 60, price: 180 },
    { id: 7, name: 'Manicure em Gel', category: 'Unhas', description: 'Cutilagem, esmaltação em gel e hidratação das mãos.', duration: 60, price: 95 },
    { id: 8, name: 'Pedicure Spa', category: 'Unhas', description: 'Esfoliação, hidratação e esmaltação tradicional.', duration: 50, price: 75 },
    { id: 9, name: 'Design de Sobrancelhas com Henna', category: 'Sobrancelhas', description: 'Mapeamento, design com pinça e aplicação de henna.', duration: 45, price: 70 },
    { id: 10, name: 'Lash Lifting', category: 'Sobrancelhas', description: 'Curvatura e tintura dos cílios naturais.', duration: 50, price: 130 },


];


export const SPECIALISTS = [
    { name: 'Marina Alves', role: 'Hair Stylist', rating: 4.9 },
    { name: 'Júlia Prado', role: 'Nail Designer', rating: 4.8 },
    { name: 'Beatriz Lemos', role: 'Esteticista', rating: 5.0 },
    { name: 'Camila Rocha', role: 'Maquiadora', rating: 4.9 },
    { name: 'Renata Dias', role: 'Designer de Sobrancelhas', rating: 4.7 },

];

export const DAYS_OF_WEEK = ['Dom', 'Seg', 'Ter', 'Qua', 'Qui', 'Sex', 'Sáb'];
export const MORNING_SLOTS = ['08:00', '09:00', '10:00', '11:00'];
export const AFTERNOON_SLOTS = ['13:30', '14:30', '15:30', '16:30', '17:30'];

export const formatBR = (value) => 'R$ ' + value.toFixed(2).replace('.', ',');
export const getInitials = (name) => name.split(' ').map((part) => part[0].join(''));